import { useEffect, useState } from "react";
import { useNavigate } from "react-router-dom";
import { getCategories, getPopular } from "../api/mockApi";
import ProductCard from "../components/ProductCard";

export default function Home() {
  const [categories, setCategories] = useState([]);
  const [active, setActive] = useState("");
  const [popular, setPopular] = useState([]);
  const [q, setQ] = useState("");
  const navigate = useNavigate();

  useEffect(() => {
    getCategories().then(setCategories);
  }, []);

  useEffect(() => {
    getPopular(active).then(setPopular);
  }, [active]);

  const search = (e) => {
    e.preventDefault();
    navigate(`/search?q=${encodeURIComponent(q)}&category=${active}`);
  };

  return (
    <div>
      <form onSubmit={search} className="search">
        <input
          value={q}
          onChange={(e) => setQ(e.target.value)}
          placeholder="Search brand or model, e.g. Casio MTP-1302"
        />
        <button type="submit">Search</button>
      </form>

      <div className="chips">
        <button className={active === "" ? "chip on" : "chip"} onClick={() => setActive("")}>
          All
        </button>
        {categories.map((c) => (
          <button
            key={c.id}
            className={active === c.id ? "chip on" : "chip"}
            onClick={() => setActive(c.id)}
          >
            {c.label}
          </button>
        ))}
      </div>

      <h2>Popular models</h2>
      {popular.length === 0 ? (
        <p className="muted">No products yet for this category.</p>
      ) : (
        <div className="grid">
          {popular.map((p) => (
            <ProductCard key={p.id} p={p} />
          ))}
        </div>
      )}
    </div>
  );
}