import 'package:flutter_test/flutter_test.dart';
import 'package:aplikasi_flutter_pertamaku/main.dart';

void main() {
  testWidgets('Menampilkan daftar Data Produk awal', (WidgetTester tester) async {
    await tester.pumpWidget(const MyApp());

    expect(find.text('Data Produk'), findsOneWidget);
    expect(find.text('Kulkas'), findsOneWidget);
    expect(find.text('TV'), findsOneWidget);
    expect(find.text('Mesin Cuci'), findsOneWidget);
  });
}
