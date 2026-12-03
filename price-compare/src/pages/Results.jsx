import { useEffect, useState } from "react";
import { useSearchParams, useNavigate } from "react-router-dom";
import { searchProducts } from "../api/mockApi";
import ProductCard from "../components/ProductCard";

export default function Results() {
  const [params] = useSearchParams();
  const navigate = useNavigate();
  const q = params.get("q") || "";
  const category = params.get("category") || "";
  const [page, setPage] = useState(1);
  const [data, setData] = useState(null);

  useEffect(() => {
    setPage(1);
  }, [q, category]);

  useEffect(() => {
    setData(null);
    searchProducts({ q, category, page, size: 4 }).then(setData);
  }, [q, category, page]);

  if (!data) return <p className="muted">Loading...</p>;

  return (
    <div>
      <button className="back" onClick={() => navigate(-1)}>
        &larr; Back
      </button>
      <h2>Results for "{q || "all"}" ({data.total})</h2>
      {data.items.length === 0 ? (
        <p className="muted">Nothing found. Try another brand or model.</p>
      ) : (
        <div className="grid">
          {data.items.map((p) => (
            <ProductCard key={p.id} p={p} />
          ))}
        </div>
      )}

      <div className="pager">
        <button disabled={page <= 1} onClick={() => setPage(page - 1)}>
          Prev
        </button>
        <span>
          Page {data.page} of {data.totalPages}
        </span>
        <button disabled={page >= data.totalPages} onClick={() => setPage(page + 1)}>
          Next
        </button>
      </div>
    </div>
  );
}