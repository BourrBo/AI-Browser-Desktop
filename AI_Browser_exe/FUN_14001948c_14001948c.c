// FUN_14001948c @ 14001948c

undefined8 * FUN_14001948c(undefined8 *param_1,undefined1 (*param_2) [32],undefined8 *param_3)

{
  ulonglong uVar1;
  undefined8 *puVar2;
  
  uVar1 = FUN_14002d22c(param_2);
  puVar2 = FUN_14001b47c(param_3,0,(undefined8 *)param_2,uVar1);
  *param_1 = 0;
  param_1[1] = 0;
  param_1[2] = 0;
  param_1[3] = 0;
  FUN_140027850(param_1,puVar2,0x20);
  puVar2[2] = 0;
  *(undefined2 *)puVar2 = 0;
  puVar2[3] = 7;
  return param_1;
}

