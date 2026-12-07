import { useState } from "react";
import Beneficiaries from "./pages/Beneficiaries.jsx";
import Transfers from "./pages/Transfers.jsx";
import Chat from "./pages/Chat.jsx";

const TABS = [
  { id: "beneficiaries", label: "Bénéficiaires", Component: Beneficiaries },
  { id: "transfers", label: "Virements", Component: Transfers },
  { id: "chat", label: "Assistant", Component: Chat },
];

export default function App() {
  const [tab, setTab] = useState("beneficiaries");
  const Active = TABS.find((t) => t.id === tab).Component;

  return (
    <div className="app">
      <header className="header">
        <h1>Banque POC</h1>
        <nav>
          {TABS.map((t) => (
            <button
              key={t.id}
              className={t.id === tab ? "tab active" : "tab"}
              onClick={() => setTab(t.id)}
            >
              {t.label}
            </button>
          ))}
        </nav>
      </header>
      <main className="content">
        <Active />
      </main>
    </div>
  );
}
