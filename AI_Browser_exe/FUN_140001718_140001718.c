// FUN_140001718 @ 140001718

undefined8 * FUN_140001718(undefined8 *param_1,undefined8 *param_2,undefined1 (*param_3) [32])

{
  ulonglong uVar1;
  undefined8 *puVar2;
  
  uVar1 = FUN_14002d22c(param_3);
  puVar2 = FID_conflict_append(param_2,(undefined8 *)param_3,uVar1);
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

