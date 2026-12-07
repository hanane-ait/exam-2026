import { useEffect, useState } from "react";
import { beneficiariesApi } from "../api.js";

const EMPTY = { firstName: "", lastName: "", rib: "", personType: "PHYSICAL" };

export default function Beneficiaries() {
  const [items, setItems] = useState([]);
  const [form, setForm] = useState(EMPTY);
  const [error, setError] = useState("");
  const [info, setInfo] = useState("");

  const load = async () => {
    try {
      setItems((await beneficiariesApi.list()) || []);
    } catch (e) {
      setError(e.message);
    }
  };

  useEffect(() => {
    load();
  }, []);

  const change = (e) => setForm({ ...form, [e.target.name]: e.target.value });

  const submit = async (e) => {
    e.preventDefault();
    setError("");
    setInfo("");
    try {
      await beneficiariesApi.create(form);
      setForm(EMPTY);
      setInfo("Bénéficiaire créé.");
      // le read model est mis a jour de facon asynchrone (CQRS)
      setTimeout(load, 500);
    } catch (e) {
      setError(e.message);
    }
  };

  return (
    <section>
      <h2>Bénéficiaires</h2>

      <form className="card form" onSubmit={submit}>
        <input name="firstName" placeholder="Prénom" value={form.firstName} onChange={change} required />
        <input name="lastName" placeholder="Nom" value={form.lastName} onChange={change} required />
        <input name="rib" placeholder="RIB (24 chiffres)" value={form.rib} onChange={change} required />
        <select name="personType" value={form.personType} onChange={change}>
          <option value="PHYSICAL">Personne physique</option>
          <option value="LEGAL">Personne morale</option>
        </select>
        <button type="submit">Ajouter</button>
      </form>

      {error && <p className="msg error">{error}</p>}
      {info && <p className="msg ok">{info}</p>}

      <table>
        <thead>
          <tr>
            <th>Prénom</th>
            <th>Nom</th>
            <th>RIB</th>
            <th>Type</th>
          </tr>
        </thead>
        <tbody>
          {items.length === 0 && (
            <tr><td colSpan="4" className="empty">Aucun bénéficiaire</td></tr>
          )}
          {items.map((b) => (
            <tr key={b.id}>
              <td>{b.firstName}</td>
              <td>{b.lastName}</td>
              <td>{b.rib}</td>
              <td>{b.personType === "LEGAL" ? "Morale" : "Physique"}</td>
            </tr>
          ))}
        </tbody>
      </table>
    </section>
  );
}
