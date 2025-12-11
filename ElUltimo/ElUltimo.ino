#include <IRremote.hpp>
#include <DHT.h>
#include <Stepper.h>
#include <Servo.h>

int receptor = 13;
int DHT1 = 3;
int Servop = 4;

int pasos = 4096;
int cadapaso(2048);
Stepper motor(pasos, 9, 11, 10, 12);

Servo servo;

#define TIPO DHT11
DHT dht(DHT1, TIPO);


long arriba_claro = 0xF30CFF00;
long abajo_oscuro = 0xE718FF00;

int elservo = 0;

void setup() {

  Serial.begin(9600);

  dht.begin();

  servo.attach(Servop);
  servo.write(0);

  motor.setSpeed(12);

  IrReceiver.begin(receptor);
}
void loop() {

  int h = dht.readHumidity();
  Serial.println((int)h);
  delay(2000);

  if (Serial.available()) {
    char niveldeH = Serial.read();
    Serial.println(niveldeH);
    if (niveldeH == 'h') {
      Serial.print("Es mucha humedad");
      servo.write(90);
      delay(1000);

      servo.write(190);
      delay(1000);

      servo.write(10);
      delay(1000);
    }
  }



  if (IrReceiver.decode()) {
    long codigo = IrReceiver.decodedIRData.decodedRawData;
    Serial.println(codigo, HEX);



    if (codigo == arriba_claro) {
      servo.write(0);
      delay(1000);

      servo.write(90);
      delay(1000);

      servo.write(180);
      delay(1000);


    } else if (codigo == abajo_oscuro) {
      motor.step(cadapaso);
    } else {
      servo.write(0);
      elservo = 0;
    }
    IrReceiver.resume();
  }
}