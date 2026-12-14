// FUN_14001d038 @ 14001d038

undefined8 * FUN_14001d038(undefined8 *param_1,undefined8 *param_2)

{
  undefined8 *puVar1;
  
  *param_1 = 0;
  param_1[1] = 0;
  param_1[2] = 0;
  param_1[3] = 0;
  puVar1 = param_2;
  if (7 < (ulonglong)param_2[3]) {
    puVar1 = (undefined8 *)*param_2;
  }
  FUN_140001b00(param_1,puVar1,param_2[2]);
  return param_1;
}

