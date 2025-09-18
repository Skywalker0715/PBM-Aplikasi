import 'package:flutter/material.dart';
import 'font_style.dart';
import 'custom_colors.dart';

void main() {
  runApp(const MyApp());
}

class MyApp extends StatelessWidget {
  const MyApp({super.key});

  @override
  Widget build(BuildContext context) {
    return MaterialApp(
      debugShowCheckedModeBanner: false,
      title: 'Flutter Demo',
      theme: ThemeData(
        colorScheme: ColorScheme.fromSeed(seedColor: Colors.white),
      ),
      home: Scaffold(
        appBar: AppBar(
          title: const Text(
            "Cashy",
            style: TextStyle(
            color: Colors.white,
          ),
        ),
          backgroundColor: darkBlue,
          actions: <Widget>[
            IconButton(
              icon: const Icon(Icons.notifications, color: Colors.white, size: 20.0),
              onPressed: () {
                // aksi ketika ditekan
                print("Notifikasi diklik");
              },
            ),
            IconButton(
              icon: const Icon(Icons.search, color: Colors.white, size: 20.0),
              onPressed: () {
                print("Search diklik");
              },
            ),
            IconButton(
              icon: const Icon(Icons.mail, color: Colors.white, size: 20.0),
              onPressed: () {
                print("Mail diklik");
              },
            ),
          ],
        ),
        body: SafeArea(
          child: Container(
            margin: EdgeInsets.only(left:23.0, top: 0, right:23.0, bottom:0),
            padding: EdgeInsets.only(left:0, top: 0, right:0, bottom:0),
          child: Row(
            mainAxisAlignment: MainAxisAlignment.center,
            children:<Widget>[
               Column (
                mainAxisAlignment: MainAxisAlignment.center,
                children: <Widget>[
                  Image(
                    image: AssetImage("assets/images/ic_payment.png"),
                    width: 200,
                    height: 200,
                  ),
                  Padding(
                    padding: EdgeInsets.only(
                        top: 20.0, bottom: 10.0
                    ),
                    child:Text("Welcome to Cashy!", style: mainHeader),
                  ),
                  Text("Your personal finance assistant \n save your money",
                      style: subHeader,
                      textAlign: TextAlign.center)
                ],
              ),
            ]
          ),
          )
          ,) ) );
  }
}