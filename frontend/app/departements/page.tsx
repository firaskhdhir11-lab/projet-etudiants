"use client";

import { useEffect, useState } from 'react';
import axios from 'axios';
import DepartementForm from '../../components/DepartementForm';

const API_BASE = process.env.NEXT_PUBLIC_API_BASE_URL || 'http://localhost:8081';

export default function DepartementsPage() {
  const [departements, setDepartements] = useState<any[]>([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState<string | null>(null);

  useEffect(() => {
    async function fetchDepartements() {
      try {
        const response = await axios.get(`${API_BASE}/api/departements`);
        setDepartements(response.data);
      } catch (err) {
        setError('Impossible de charger les départements.');
      } finally {
        setLoading(false);
      }
    }

    fetchDepartements();
  }, []);

  return (
    <main className="min-h-screen p-8">
      <div className="max-w-5xl mx-auto">
        <h1 className="text-3xl font-bold mb-6">Gestion des départements</h1>
        {loading && <p>Chargement des départements...</p>}
        {error && <p className="text-red-600">{error}</p>}
        {!loading && !error && (
          <div className="space-y-6">
            <div className="grid gap-4 md:grid-cols-2">
              {departements.map((departement) => (
                <div key={departement.id} className="rounded-xl border border-slate-200 bg-white p-4 shadow-sm">
                  <h2 className="text-xl font-semibold">{departement.nom}</h2>
                  <p className="mt-2 text-sm text-slate-600">ID : {departement.id}</p>
                </div>
              ))}
            </div>
            <DepartementForm />
          </div>
        )}
      </div>
    </main>
  );
}
