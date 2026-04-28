"use client";

import { useEffect, useState } from 'react';
import axios from 'axios';
import EtudiantCard from '../../components/EtudiantCard';

const API_BASE = process.env.NEXT_PUBLIC_API_BASE_URL || 'http://localhost:8081';

export default function EtudiantsPage() {
  const [etudiants, setEtudiants] = useState<any[]>([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState<string | null>(null);

  useEffect(() => {
    async function fetchEtudiants() {
      try {
        const response = await axios.get(`${API_BASE}/api/etudiants`);
        setEtudiants(response.data);
      } catch (err) {
        setError('Impossible de charger les étudiants.');
      } finally {
        setLoading(false);
      }
    }

    fetchEtudiants();
  }, []);

  return (
    <main className="min-h-screen p-8">
      <div className="max-w-6xl mx-auto">
        <h1 className="text-3xl font-bold mb-6">Liste des étudiants</h1>
        {loading && <p>Chargement des étudiants...</p>}
        {error && <p className="text-red-600">{error}</p>}
        {!loading && !error && (
          <div className="grid gap-4">{
            etudiants.map((etudiant) => (
              <EtudiantCard key={etudiant.id} etudiant={etudiant} />
            ))
          }</div>
        )}
      </div>
    </main>
  );
}
