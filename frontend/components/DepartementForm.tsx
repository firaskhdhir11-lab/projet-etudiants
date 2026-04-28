'use client';

import { useState } from 'react';
import axios from 'axios';

const API_BASE = process.env.NEXT_PUBLIC_API_BASE_URL || 'http://localhost:8081';

export default function DepartementForm() {
  const [nom, setNom] = useState('');
  const [isSaving, setIsSaving] = useState(false);
  const [message, setMessage] = useState('');

  const handleSubmit = async (event: React.FormEvent<HTMLFormElement>) => {
    event.preventDefault();
    setIsSaving(true);
    try {
      await axios.post(`${API_BASE}/api/departements`, { nom });
      setMessage('Département créé avec succès.');
      setNom('');
    } catch (error) {
      setMessage('Erreur lors de la création du département.');
    } finally {
      setIsSaving(false);
    }
  };

  return (
    <form onSubmit={handleSubmit} className="rounded-xl border border-slate-200 bg-white p-6 shadow-sm">
      <h2 className="mb-4 text-xl font-semibold">Ajouter un département</h2>
      <div className="space-y-4">
        <label className="block">
          <span className="text-sm font-medium text-slate-700">Nom du département</span>
          <input
            type="text"
            value={nom}
            onChange={(event) => setNom(event.target.value)}
            className="mt-2 w-full rounded-lg border border-slate-300 p-3 focus:border-sky-500 focus:outline-none"
          />
        </label>
        <button
          type="submit"
          disabled={isSaving}
          className="rounded-lg bg-sky-600 px-4 py-2 text-white hover:bg-sky-700 disabled:cursor-not-allowed disabled:bg-slate-400"
        >
          {isSaving ? 'Enregistrement...' : 'Créer'}
        </button>
        {message && <p className="text-sm text-slate-600">{message}</p>}
      </div>
    </form>
  );
}
