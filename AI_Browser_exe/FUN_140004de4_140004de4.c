// FUN_140004de4 @ 140004de4

longlong FUN_140004de4(longlong param_1,undefined8 *param_2,undefined8 *param_3)

{
  undefined8 *puVar1;
  undefined8 *puVar2;
  
  puVar1 = *(undefined8 **)(param_1 + 0x40);
  if (puVar1 == *(undefined8 **)(param_1 + 0x48)) {
    FUN_140001f24((longlong *)(param_1 + 0x38),puVar1,param_2);
  }
  else {
    *puVar1 = 0;
    puVar1[1] = 0;
    puVar1[2] = 0;
    puVar1[3] = 0;
    puVar2 = param_2;
    if (7 < (ulonglong)param_2[3]) {
      puVar2 = (undefined8 *)*param_2;
    }
    FUN_140001b00(puVar1,puVar2,param_2[2]);
    *(longlong *)(param_1 + 0x40) = *(longlong *)(param_1 + 0x40) + 0x20;
  }
  puVar1 = *(undefined8 **)(param_1 + 0x58);
  if (puVar1 == *(undefined8 **)(param_1 + 0x60)) {
    FUN_140001f24((longlong *)(param_1 + 0x50),puVar1,param_3);
  }
  else {
    *puVar1 = 0;
    puVar1[1] = 0;
    puVar1[2] = 0;
    puVar1[3] = 0;
    puVar2 = param_3;
    if (7 < (ulonglong)param_3[3]) {
      puVar2 = (undefined8 *)*param_3;
    }
    FUN_140001b00(puVar1,puVar2,param_3[2]);
    *(longlong *)(param_1 + 0x58) = *(longlong *)(param_1 + 0x58) + 0x20;
  }
  return param_1;
}

