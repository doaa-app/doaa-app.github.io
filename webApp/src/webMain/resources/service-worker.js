/* مدیریت کش منابع ثابت برنامک دعا */

// با هر انتشار نسخه جدید برنامه، این مقدار را تغییر بده.
const CACHE_PREFIX = "doaa-app-";
const CACHE_VERSION = "v1";
const CACHE_NAME = CACHE_PREFIX + CACHE_VERSION;

// پسوند منابع ثابت برنامه
const STATIC_EXTENSIONS =
    /\.(?:js|wasm|css|json|ttf|woff2?|otf|png|jpe?g|svg|webp|ico|xml)$/i;

// نصب Service Worker جدید
self.addEventListener("install", (event) => {
    // اجازه می‌دهیم نسخه قبلی تا بسته‌شدن صفحات تحت کنترلش فعال بماند.
    // این کار از ترکیب منابع نسخه‌های مختلف جلوگیری می‌کند.
    event.waitUntil(Promise.resolve());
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

// دریافت HTML از شبکه با امکان استفاده از نسخه ذخیره‌شده
async function networkFirst(request) {
    const cache = await caches.open(CACHE_NAME);

    try {
        const response = await fetch(request);

        if (response.ok && response.type === "basic") {
            try {
                await cache.put(request, response.clone());
            } catch {
                // خطای کش نباید پاسخ شبکه را مختل کند.
            }
        }

        return response;
    } catch {
        const cachedResponse = await cache.match(request);

        if (cachedResponse) {
            return cachedResponse;
        }

        return new Response(
            "برای اجرای برنامک، اتصال به اینترنت ضروری است.",
            {
                status: 503,
                headers: {
                    "Content-Type": "text/plain; charset=utf-8"
                }
            }
        );
    }
}

// مدیریت درخواست‌های شبکه
self.addEventListener("fetch", (event) => {
    const request = event.request;
    const url = new URL(request.url);

    // صفحات HTML همیشه ابتدا از شبکه دریافت می‌شوند.
    if (request.mode === "navigate") {
        event.respondWith(networkFirst(request));
        return;
    }

    // سایر درخواست‌ها فقط در صورت ثابت و هم‌مبدأ بودن بررسی می‌شوند.
    if (!isCacheableRequest(request, url)) {
        return;
    }

    // منابع ثابت با Cache First دریافت می‌شوند.
    event.respondWith(cacheFirst(request));
});