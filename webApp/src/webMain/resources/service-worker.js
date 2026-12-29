/* مدیریت کش منابع ثابت برنامک دعا */

// با هر انتشار نسخه جدید برنامه، این مقدار را تغییر بده.
const CACHE_PREFIX = "doaa-app-";
const CACHE_VERSION = "v25";
const CACHE_NAME = CACHE_PREFIX + CACHE_VERSION;

// پسوند منابع ثابت برنامه
const STATIC_EXTENSIONS =
    /\.(?:js|wasm|css|json|ttf|woff2?|otf|png|jpe?g|svg|webp|ico|xml)$/i;

// فعال‌سازی فوری نسخه جدید Service Worker
self.addEventListener("install", (event) => {
    event.waitUntil(self.skipWaiting());
});

// فعال‌سازی نسخه جدید و پاک‌سازی کش‌های قدیمی
self.addEventListener("activate", (event) => {
    event.waitUntil(
        (async () => {
            const cacheNames = await caches.keys();

            await Promise.all(
                cacheNames
                    .filter(
                        (name) =>
                            name.startsWith(CACHE_PREFIX) &&
                            name !== CACHE_NAME
                    )
                    .map((name) => caches.delete(name))
            );

            // اعمال Service Worker جدید روی صفحه‌های باز
            await self.clients.claim();
        })()
    );
});

// بررسی امکان کش‌کردن درخواست
function isCacheableRequest(request, url) {
    if (request.method !== "GET") return false;
    if (url.origin !== self.location.origin) return false;
    if (request.headers.has("range")) return false;

    // فایل Service Worker نباید وارد کش شود.
    if (url.pathname.endsWith("/service-worker.js")) return false;

    // فقط منابع ثابت برنامه قابل کش هستند.
    return STATIC_EXTENSIONS.test(url.pathname);
}

// دریافت منبع و ذخیره پاسخ معتبر
async function fetchAndCache(request) {
    const response = await fetch(request);

    if (response.ok && response.type === "basic") {
        try {
            const cache = await caches.open(CACHE_NAME);
            await cache.put(request, response.clone());
        } catch {
            // خطای کش نباید دریافت منبع را مختل کند.
        }
    }

    return response;
}

// دریافت از کش و در صورت نبود، دریافت از شبکه
async function cacheFirst(request) {
    const cache = await caches.open(CACHE_NAME);
    const cachedResponse = await cache.match(request);

    if (cachedResponse) {
        return cachedResponse;
    }

    return fetchAndCache(request);
}

// مدیریت درخواست‌های منابع ثابت
self.addEventListener("fetch", (event) => {

    // غیرفعال‌سازی کش در محیط توسعه
    if (
        self.location.hostname === "localhost" ||
        self.location.hostname === "127.0.0.1"
    ) {
        return;
    }

    const request = event.request;
    const url = new URL(request.url);

    // HTML، احراز هویت و سایر درخواست‌ها
    // مستقیما توسط مرورگر مدیریت می‌شوند.
    if (!isCacheableRequest(request, url)) {
        return;
    }

    // منابع ثابت با Cache First دریافت می‌شوند.
    event.respondWith(cacheFirst(request));
});