// FUN_14001ff50 @ 14001ff50

longlong FUN_14001ff50(longlong param_1,undefined8 *param_2)

{
  undefined8 *puVar1;
  undefined8 *puVar2;
  
  puVar1 = *(undefined8 **)(param_1 + 0xd8);
  if (puVar1 == *(undefined8 **)(param_1 + 0xe0)) {
    FUN_140001f24((longlong *)(param_1 + 0xd0),puVar1,param_2);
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
    *(longlong *)(param_1 + 0xd8) = *(longlong *)(param_1 + 0xd8) + 0x20;
  }
  return param_1;
}

