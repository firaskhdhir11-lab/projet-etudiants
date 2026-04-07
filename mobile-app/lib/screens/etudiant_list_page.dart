// lib/screens/etudiant_list_page.dart

import 'package:flutter/material.dart';
import '../models/etudiant.dart';
import '../services/etudiant_service.dart';
import '../widgets/etudiant_card.dart';

class EtudiantListPage extends StatefulWidget {
  const EtudiantListPage({super.key});

  @override
  State<EtudiantListPage> createState() => _EtudiantListPageState();
}

class _EtudiantListPageState extends State<EtudiantListPage> {
  final EtudiantService _service = EtudiantService();

  late Future<List<Etudiant>> _futureEtudiants;

  @override
  void initState() {
    super.initState();
    _futureEtudiants = _service.fetchEtudiants();
  }

  void _refresh() {
    setState(() {
      _futureEtudiants = _service.fetchEtudiants();
    });
  }

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: AppBar(
        title: const Text('Liste des Étudiants'),
        backgroundColor: Theme.of(context).colorScheme.primary,
        foregroundColor: Colors.white,
        actions: [
          IconButton(
            icon: const Icon(Icons.refresh),
            tooltip: 'Actualiser',
            onPressed: _refresh,
          ),
        ],
      ),
      body: FutureBuilder<List<Etudiant>>(
        future: _futureEtudiants,
        builder: (context, snapshot) {
          // Chargement
          if (snapshot.connectionState == ConnectionState.waiting) {
            return const Center(
              child: Column(
                mainAxisAlignment: MainAxisAlignment.center,
                children: [
                  CircularProgressIndicator(),
                  SizedBox(height: 16),
                  Text('Chargement des étudiants…'),
                ],
              ),
            );
          }

          // Erreur
          if (snapshot.hasError) {
            return Center(
              child: Padding(
                padding: const EdgeInsets.all(24),
                child: Column(
                  mainAxisAlignment: MainAxisAlignment.center,
                  children: [
                    const Icon(Icons.error_outline, size: 64, color: Colors.red),
                    const SizedBox(height: 16),
                    Text(
                      'Erreur de connexion',
                      style: Theme.of(context).textTheme.titleLarge,
                    ),
                    const SizedBox(height: 8),
                    Text(
                      snapshot.error.toString(),
                      textAlign: TextAlign.center,
                      style: TextStyle(color: Colors.grey[600], fontSize: 13),
                    ),
                    const SizedBox(height: 24),
                    ElevatedButton.icon(
                      onPressed: _refresh,
                      icon: const Icon(Icons.refresh),
                      label: const Text('Réessayer'),
                    ),
                  ],
                ),
              ),
            );
          }

          // Données reçues
          final etudiants = snapshot.data!;

          if (etudiants.isEmpty) {
            return const Center(
              child: Text('Aucun étudiant trouvé.'),
            );
          }

          return Column(
            children: [
              // Compteur
              Container(
                width: double.infinity,
                padding: const EdgeInsets.symmetric(horizontal: 16, vertical: 10),
                color: Theme.of(context).colorScheme.primaryContainer,
                child: Text(
                  '${etudiants.length} étudiant(s) trouvé(s)',
                  style: TextStyle(
                    fontWeight: FontWeight.w600,
                    color: Theme.of(context).colorScheme.onPrimaryContainer,
                  ),
                ),
              ),

              // Liste
              Expanded(
                child: ListView.builder(
                  padding: const EdgeInsets.only(top: 8, bottom: 16),
                  itemCount: etudiants.length,
                  itemBuilder: (context, index) {
                    return EtudiantCard(etudiant: etudiants[index]);
                  },
                ),
              ),
            ],
          );
        },
      ),
    );
  }
}
