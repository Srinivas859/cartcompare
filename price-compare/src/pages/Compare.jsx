import { useEffect, useState } from "react";
import { useParams, Link, useNavigate } from "react-router-dom";
import { getCompare } from "../api/mockApi";

export default function Compare() {
  const { id } = useParams();
  const navigate = useNavigate();
  const [p, setP] = useState(undefined);

  useEffect(() => {
    getCompare(id).then(setP);
  }, [id]);

  if (p === undefined) return <p className="muted">Loading...</p>;
  if (p === null) return <p>Product not found. <Link to="/">Go home</Link></p>;

  return (
    <div>
      <button className="back" onClick={() => navigate(-1)}>
        &larr; Back
      </button>
      <div className="detail">
        <img src={p.image} alt={p.title} />
        <div>
          <h2>{p.title}</h2>
          <div className="muted">
            {p.brand} | Model {p.model}
          </div>
        </div>
      </div>

      <h3>Compare prices</h3>
      {p.offers.map((o, i) => (
        <div key={o.store} className={i === 0 ? "offer best" : "offer"}>
          <div>
            <strong>{o.store}</strong>
            {i === 0 && <span className="tag">Lowest</span>}
          </div>
          <div className="price">₹{o.price.toLocaleString("en-IN")}</div>
          <a href={o.url} target="_blank" rel="noreferrer" className="buy">
            Buy on {o.store}
          </a>
        </div>
      ))}
      <p className="muted">Prices may vary on the store site.</p>
    </div>
  );
}