import { useEffect, useRef, useState } from "react";
import { chatApi } from "../api.js";

export default function Chat() {
  const [messages, setMessages] = useState([
    { role: "assistant", text: "Bonjour ! Posez-moi vos questions sur vos bénéficiaires et vos virements." },
  ]);
  const [input, setInput] = useState("");
  const [conversationId, setConversationId] = useState(null);
  const [loading, setLoading] = useState(false);
  const endRef = useRef(null);

  useEffect(() => {
    endRef.current?.scrollIntoView({ behavior: "smooth" });
  }, [messages, loading]);

  const send = async (e) => {
    e.preventDefault();
    const text = input.trim();
    if (!text || loading) return;

    setMessages((m) => [...m, { role: "user", text }]);
    setInput("");
    setLoading(true);

    try {
      const res = await chatApi.send(text, conversationId);
      setConversationId(res.conversationId);
      setMessages((m) => [...m, { role: "assistant", text: res.response }]);
    } catch (err) {
      setMessages((m) => [...m, { role: "assistant", text: `Erreur : ${err.message}`, error: true }]);
    } finally {
      setLoading(false);
    }
  };

  return (
    <section>
      <h2>Assistant conversationnel</h2>
      <div className="chat card">
        <div className="chat-messages">
          {messages.map((m, i) => (
            <div key={i} className={`bubble ${m.role} ${m.error ? "error" : ""}`}>
              {m.text}
            </div>
          ))}
          {loading && <div className="bubble assistant">…</div>}
          <div ref={endRef} />
        </div>
        <form className="chat-form" onSubmit={send}>
          <input
            value={input}
            onChange={(e) => setInput(e.target.value)}
            placeholder="Ex : Quels sont les virements en attente ?"
          />
          <button type="submit" disabled={loading}>Envoyer</button>
        </form>
      </div>
    </section>
  );
}
