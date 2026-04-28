type EtudiantCardProps = {
  etudiant: {
    id: number;
    nom: string;
    prenom: string;
    departement?: string;
  };
};

export default function EtudiantCard({ etudiant }: EtudiantCardProps) {
  return (
    <div className="rounded-xl border border-slate-200 bg-white p-6 shadow-sm">
      <h2 className="text-xl font-semibold">{etudiant.prenom} {etudiant.nom}</h2>
      <p className="mt-2 text-slate-600">ID : {etudiant.id}</p>
      {etudiant.departement && <p className="mt-1 text-slate-600">Département : {etudiant.departement}</p>}
    </div>
  );
}
