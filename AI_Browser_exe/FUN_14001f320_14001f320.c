// FUN_14001f320 @ 14001f320

undefined8 * FUN_14001f320(undefined8 *param_1,short *param_2)

{
  ulonglong *puVar1;
  ulonglong uVar2;
  ulonglong uVar3;
  short *psVar4;
  
  uVar2 = FUN_14002d22c((undefined1 (*) [32])&DAT_140057474);
  psVar4 = param_2;
  if (7 < *(ulonglong *)(param_2 + 0xc)) {
    psVar4 = *(short **)param_2;
  }
  puVar1 = (ulonglong *)(param_2 + 8);
  uVar2 = FUN_14001f270(psVar4,*puVar1,0xffffffffffffffff,(short *)&DAT_140057474,uVar2);
  uVar3 = FUN_14002d22c((undefined1 (*) [32])&DAT_140056848);
  psVar4 = param_2;
  if (7 < *(ulonglong *)(param_2 + 0xc)) {
    psVar4 = *(short **)param_2;
  }
  uVar3 = FUN_14001f270(psVar4,*puVar1,0xffffffffffffffff,(short *)&DAT_140056848,uVar3);
  if ((uVar2 == 0xffffffffffffffff) || ((uVar2 < uVar3 && (uVar3 != 0xffffffffffffffff)))) {
    *param_1 = 0;
    param_1[1] = 0;
    param_1[2] = 0;
    param_1[3] = 0;
    if (7 < *(ulonglong *)(param_2 + 0xc)) {
      param_2 = *(short **)param_2;
    }
    FUN_140001b00(param_1,(undefined8 *)param_2,*puVar1);
  }
  else {
    *param_1 = 0;
    param_1[1] = 0;
    param_1[2] = 0;
    param_1[3] = 0;
    if (*puVar1 < uVar2) {
      uVar2 = *puVar1;
    }
    if (7 < *(ulonglong *)(param_2 + 0xc)) {
      param_2 = *(short **)param_2;
    }
    FUN_140001934(param_1,(undefined8 *)param_2,uVar2);
  }
  return param_1;
}

