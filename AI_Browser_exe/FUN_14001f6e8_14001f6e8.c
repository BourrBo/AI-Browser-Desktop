// FUN_14001f6e8 @ 14001f6e8

longlong * FUN_14001f6e8(longlong *param_1,undefined8 *param_2,undefined8 *param_3,longlong param_4)

{
  undefined8 *puVar1;
  undefined8 *puVar2;
  
  for (; param_2 != param_3; param_2 = param_2 + 4) {
    puVar1 = *(undefined8 **)(param_4 + 0x18);
    if (puVar1 == *(undefined8 **)(param_4 + 0x20)) {
      FUN_140001f24((longlong *)(param_4 + 0x10),puVar1,param_2);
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
      *(longlong *)(param_4 + 0x18) = *(longlong *)(param_4 + 0x18) + 0x20;
    }
  }
  *param_1 = param_4;
  return param_1;
}

