void setup() {
  Serial.begin(9600);
  delay(1000);
  pinMode(12,OUTPUT);
  pinMode(11,OUTPUT);
  pinMode(10,OUTPUT);
}

void loop() {
  if (Serial.available() > 0){
    String Command = Serial.readStringUntil('\n');
    Command.toUpperCase();

    if (Command == "START"){
      Serial.println("Arduino Responce: Wings Expanding");
      digitalWrite(12,LOW);
      digitalWrite(11,LOW);
      digitalWrite(10,HIGH);
    } else if (Command == "IDLE"){
      Serial.println("Arduino Responce: Wings Idle");
      digitalWrite(12,LOW);
      digitalWrite(11,HIGH);
      digitalWrite(10,LOW);
    }else if (Command == "STOP"){
      Serial.println("Arduino Responce: Stopping Wings");
      digitalWrite(12,HIGH);
      digitalWrite(11,LOW);
      digitalWrite(10,LOW);
    } else{
      Serial.println("Arduino Responce: Unknown Command");
      digitalWrite(12,LOW);
      digitalWrite(11,LOW);
      digitalWrite(10,LOW);
    }
  }
}
