// FUN_140008c64 @ 140008c64

undefined8 * FUN_140008c64(undefined8 *param_1,longlong param_2,undefined8 *param_3)

{
  undefined8 *puVar1;
  
  for (; param_2 != 0; param_2 = param_2 + -1) {
    *param_3 = 0;
    param_3[1] = 0;
    param_3[2] = 0;
    param_3[3] = 0;
    puVar1 = param_1;
    if (7 < (ulonglong)param_1[3]) {
      puVar1 = (undefined8 *)*param_1;
    }
    FUN_140001b00(param_3,puVar1,param_1[2]);
    param_3 = param_3 + 4;
    param_1 = param_1 + 4;
  }
  return param_3;
}

