// FUN_140018ac4 @ 140018ac4

undefined8 * FUN_140018ac4(undefined8 *param_1,ushort *param_2)

{
  ulonglong *puVar1;
  ulonglong uVar2;
  longlong lVar3;
  ulonglong uVar4;
  ushort *puVar5;
  ulonglong uVar6;
  
  uVar2 = FUN_14002d22c((undefined1 (*) [32])&DAT_140056848);
  puVar5 = param_2;
  if (7 < *(ulonglong *)(param_2 + 0xc)) {
    puVar5 = *(ushort **)param_2;
  }
  puVar1 = (ulonglong *)(param_2 + 8);
  lVar3 = FUN_140018910(puVar5,*puVar1,0xffffffffffffffff,(ushort *)&DAT_140056848,uVar2);
  *param_1 = 0;
  param_1[1] = 0;
  param_1[2] = 0;
  param_1[3] = 0;
  if (lVar3 == -1) {
    if (7 < *(ulonglong *)(param_2 + 0xc)) {
      param_2 = *(ushort **)param_2;
    }
    FUN_140001b00(param_1,(undefined8 *)param_2,*puVar1);
  }
  else {
    uVar2 = lVar3 + 1;
    if (*puVar1 < uVar2) {
                    /* WARNING: Subroutine does not return */
      FUN_14000ea34();
    }
    uVar4 = *puVar1 - uVar2;
    uVar6 = 0xffffffffffffffff;
    if (uVar4 != 0xffffffffffffffff) {
      uVar6 = uVar4;
    }
    if (7 < *(ulonglong *)(param_2 + 0xc)) {
      param_2 = *(ushort **)param_2;
    }
    FUN_140001934(param_1,(undefined8 *)(param_2 + uVar2),uVar6);
  }
  return param_1;
}

