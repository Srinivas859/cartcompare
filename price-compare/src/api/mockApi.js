// import { amazonData } from "../data/amazon";
// import { flipkartData } from "../data/flipkart";
// import { snapdealData } from "../data/snapdeal";
// import { meeshoData } from "../data/meesho.js";

// const stores = {
//   Amazon: amazonData,
//   Flipkart: flipkartData,
//   Snapdeal: snapdealData,
//   Meesho: meeshoData,
// };

// const delay = (ms = 300) => new Promise((r) => setTimeout(r, ms));

// // Group the same product across stores into one entry
// function buildProducts() {
//   const merged = {};
//   for (const [storeName, data] of Object.entries(stores)) {
//     for (const [key, item] of Object.entries(data)) {
//       if (!merged[key]) {
//         merged[key] = { id: key, title: item.title, brand: item.brand, model: item.model, category: item.category, image: item.image, offers: [] };
//       }
//       merged[key].offers.push({ store: storeName, price: item.price, url: item.url });
//     }
//   }
//   return Object.values(merged).map((p) => ({
//     ...p,
//     offers: p.offers.sort((a, b) => a.price - b.price),
//     lowestPrice: Math.min(...p.offers.map((o) => o.price)),
//     storeCount: p.offers.length,
//   }));
// }

// // GET /api/categories
// export async function getCategories() {
//   await delay(100);
//   return [
//     { id: "watches", label: "Watches" },
//     { id: "shoes", label: "Shoes" },
//     { id: "mobiles", label: "Mobiles" },
//   ];
// }

// // GET /api/products/popular?category=watches
// export async function getPopular(category) {
//   await delay();
//   return buildProducts().filter((p) => !category || p.category === category).slice(0, 4);
// }

// // GET /api/products/search?q=casio&category=watches&page=1&size=4
// export async function searchProducts({ q = "", category = "", page = 1, size = 4 }) {
//   await delay();
//   const term = q.trim().toLowerCase();
//   let list = buildProducts().filter((p) => !category || p.category === category);
//   if (term) {
//     list = list.filter((p) => `${p.brand} ${p.model} ${p.title}`.toLowerCase().includes(term));
//   }
//   const total = list.length;
//   const start = (page - 1) * size;
//   return { items: list.slice(start, start + size), page, size, total, totalPages: Math.max(1, Math.ceil(total / size)) };
// }

// // GET /api/products/{id}/compare
// export async function getCompare(id) {
//   await delay();
//   return buildProducts().find((p) => p.id === id) || null;
// }

const BASE_URL = "http://localhost:8080/api";

async function get(path) {
  const res = await fetch(`${BASE_URL}${path}`);
  if (res.status === 404) return null;
  if (!res.ok) throw new Error(`Request failed: ${res.status}`);
  return res.json();
}

// GET /api/categories
export function getCategories() {
  return get("/categories");
}

// GET /api/products/popular?category=watches
export function getPopular(category = "") {
  return get(`/products/popular?category=${encodeURIComponent(category)}`);
}

// GET /api/products/search?q=casio&category=watches&page=1&size=4
export function searchProducts({ q = "", category = "", page = 1, size = 4 }) {
  const params = new URLSearchParams({ q, category, page, size });
  return get(`/products/search?${params}`);
}

// GET /api/products/{id}/compare
export function getCompare(id) {
  return get(`/products/${encodeURIComponent(id)}/compare`);
}