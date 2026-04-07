// lib/models/etudiant.dart

class Etudiant {
  final int id;
  final String cin;
  final String nom;
  final String dateNaissance;

  Etudiant({
    required this.id,
    required this.cin,
    required this.nom,
    required this.dateNaissance,
  });

  /// Désérialisation depuis JSON
  factory Etudiant.fromJson(Map<String, dynamic> json) {
    return Etudiant(
      id: json['id'] as int,
      cin: json['cin'] as String,
      nom: json['nom'] as String,
      dateNaissance: json['dateNaissance'] as String,
    );
  }

  /// Sérialisation vers JSON
  Map<String, dynamic> toJson() {
    return {
      'id': id,
      'cin': cin,
      'nom': nom,
      'dateNaissance': dateNaissance,
    };
  }

  @override
  String toString() => 'Etudiant(id: $id, cin: $cin, nom: $nom)';
}
