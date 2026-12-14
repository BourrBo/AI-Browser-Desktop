// FUN_1400236d4 @ 1400236d4

void FUN_1400236d4(undefined8 *param_1)

{
  undefined8 *puVar1;
  undefined8 *puVar2;
  
  puVar2 = (undefined8 *)FUN_140026798(0x28);
  if (puVar2 == (undefined8 *)0x0) {
    puVar2 = (undefined8 *)0x0;
  }
  else {
    puVar2 = FUN_140023654(puVar2,param_1[1]);
  }
  puVar1 = *(undefined8 **)*param_1;
  *(undefined8 **)*param_1 = puVar2;
  if (puVar1 != (undefined8 *)0x0) {
    (**(code **)*puVar1)(puVar1,1);
  }
  return;
}

