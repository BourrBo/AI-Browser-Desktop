// FUN_14000160c @ 14000160c

undefined8 * FUN_14000160c(undefined8 *param_1,undefined8 *param_2,undefined8 *param_3)

{
  undefined8 *puVar1;
  
  puVar1 = param_3;
  if (7 < (ulonglong)param_3[3]) {
    puVar1 = (undefined8 *)*param_3;
  }
  puVar1 = FID_conflict_append(param_2,puVar1,param_3[2]);
  *param_1 = 0;
  param_1[1] = 0;
  param_1[2] = 0;
  param_1[3] = 0;
  FUN_140027850(param_1,puVar1,0x20);
  puVar1[2] = 0;
  *(undefined2 *)puVar1 = 0;
  puVar1[3] = 7;
  return param_1;
}

