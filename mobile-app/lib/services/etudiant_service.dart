// lib/services/etudiant_service.dart

import 'dart:convert';
import 'package:http/http.dart' as http;
import '../models/etudiant.dart';

class EtudiantService {
  // ⚠️ Remplacez par l'IP de votre machine (pas localhost sur mobile physique)
  // Émulateur Android  → http://10.0.2.2:8080
  // Appareil physique  → http://<VOTRE_IP_LOCALE>:8080
  // iOS Simulator      → http://localhost:8080
  static const String _baseUrl = 'http://10.0.2.2:8080';

  /// Récupère la liste de tous les étudiants depuis l'API
  Future<List<Etudiant>> fetchEtudiants() async {
    final Uri url = Uri.parse('$_baseUrl/api/etudiants');

    try {
      final http.Response response = await http
          .get(url, headers: {'Content-Type': 'application/json'})
          .timeout(const Duration(seconds: 10));

      if (response.statusCode == 200) {
        final List<dynamic> jsonList = json.decode(response.body);
        return jsonList.map((json) => Etudiant.fromJson(json)).toList();
      } else {
        throw Exception(
          'Erreur serveur : ${response.statusCode} - ${response.reasonPhrase}',
        );
      }
    } catch (e) {
      throw Exception('Impossible de contacter l\'API : $e');
    }
  }
}
