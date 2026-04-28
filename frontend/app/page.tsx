import Link from 'next/link';

export default function HomePage() {
  return (
    <main className="min-h-screen bg-slate-50 p-8">
      <div className="mx-auto max-w-4xl rounded-3xl bg-white p-10 shadow-lg">
        <h1 className="text-4xl font-bold mb-6">Bienvenue dans la gestion des étudiants</h1>
        <p className="mb-6 text-slate-700">Utilisez la gateway API pour naviguer entre les listes d'étudiants et de départements.</p>
        <div className="grid gap-4 md:grid-cols-2">
          <Link href="/etudiants" className="rounded-2xl bg-sky-600 px-6 py-5 text-center text-white shadow hover:bg-sky-700">
            Voir les étudiants
          </Link>
          <Link href="/departements" className="rounded-2xl bg-slate-800 px-6 py-5 text-center text-white shadow hover:bg-slate-900">
            Gérer les départements
          </Link>
        </div>
      </div>
    </main>
  );
}
