import { useEffect, useState } from "react";
import { transfersApi } from "../api.js";

const EMPTY = { sourceAccount: "", destinationAccount: "", amount: "" };
const STATUSES = ["PENDING", "COMPLETED", "CANCELLED"];

export default function Transfers() {
  const [items, setItems] = useState([]);
  const [form, setForm] = useState(EMPTY);
  const [error, setError] = useState("");
  const [info, setInfo] = useState("");

  const load = async () => {
    try {
      setItems((await transfersApi.list()) || []);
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
      await transfersApi.create({ ...form, amount: Number(form.amount) });
      setForm(EMPTY);
      setInfo("Virement créé.");
      setTimeout(load, 500);
    } catch (e) {
      setError(e.message);
    }
  };

  const changeStatus = async (id, status) => {
    setError("");
    setInfo("");
    try {
      await transfersApi.updateStatus(id, status);
      setInfo(`État mis à jour : ${status}`);
      setTimeout(load, 500);
    } catch (e) {
      setError(e.message);
    }
  };

  return (
    <section>
      <h2>Virements</h2>

      <form className="card form" onSubmit={submit}>
        <input name="sourceAccount" placeholder="Compte source" value={form.sourceAccount} onChange={change} required />
        <input name="destinationAccount" placeholder="Compte destinataire" value={form.destinationAccount} onChange={change} required />
        <input name="amount" type="number" step="0.01" placeholder="Montant (> 100 DH)" value={form.amount} onChange={change} required />
        <button type="submit">Créer le virement</button>
      </form>

      {error && <p className="msg error">{error}</p>}
      {info && <p className="msg ok">{info}</p>}

      <table>
        <thead>
          <tr>
            <th>Source</th>
            <th>Destinataire</th>
            <th>Montant</th>
            <th>État</th>
            <th>Changer l'état</th>
          </tr>
        </thead>
        <tbody>
          {items.length === 0 && (
            <tr><td colSpan="5" className="empty">Aucun virement</td></tr>
          )}
          {items.map((t) => (
            <tr key={t.id}>
              <td>{t.sourceAccount}</td>
              <td>{t.destinationAccount}</td>
              <td>{t.amount} DH</td>
              <td><span className={`badge ${t.status}`}>{t.status}</span></td>
              <td>
                {STATUSES.filter((s) => s !== t.status).map((s) => (
                  <button key={s} className="small" onClick={() => changeStatus(t.id, s)}>
                    {s}
                  </button>
                ))}
              </td>
            </tr>
          ))}
        </tbody>
      </table>
    </section>
  );
}
