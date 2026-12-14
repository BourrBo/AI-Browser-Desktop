// FUN_14000a72c @ 14000a72c

void FUN_14000a72c(longlong *param_1,ulonglong param_2)

{
  longlong *plVar1;
  LPVOID pvVar2;
  longlong lVar3;
  ulonglong uVar4;
  LPVOID pvVar5;
  longlong *plVar6;
  
  if (0x7ffffffffffffff < param_2) {
                    /* WARNING: Subroutine does not return */
    FUN_140004dd0();
  }
  plVar6 = (longlong *)*param_1;
  uVar4 = param_1[2] - (longlong)plVar6 >> 5;
  if (0x7ffffffffffffff - (uVar4 >> 1) < uVar4) {
    uVar4 = 0x7ffffffffffffff;
  }
  else {
    uVar4 = (uVar4 >> 1) + uVar4;
    if (uVar4 < param_2) {
      uVar4 = param_2;
    }
  }
  lVar3 = 0;
  if (plVar6 != (longlong *)0x0) {
    plVar1 = (longlong *)param_1[1];
    for (; plVar6 != plVar1; plVar6 = plVar6 + 4) {
      FID_conflict__Tidy_deallocate(plVar6);
    }
    pvVar2 = (LPVOID)*param_1;
    pvVar5 = pvVar2;
    if ((0xfff < (param_1[2] - (longlong)pvVar2 & 0xffffffffffffffe0U)) &&
       (pvVar5 = *(LPVOID *)((longlong)pvVar2 + -8),
       0x1f < (ulonglong)((longlong)pvVar2 + (-8 - (longlong)pvVar5)))) {
                    /* WARNING: Subroutine does not return */
      FUN_14002d050();
    }
    thunk_FUN_14002d0c8(pvVar5);
    *param_1 = 0;
    param_1[1] = 0;
    param_1[2] = 0;
  }
  if (uVar4 < 0x800000000000000) {
    uVar4 = uVar4 * 0x20;
    if (uVar4 < 0x1000) {
      if (uVar4 != 0) {
        lVar3 = FUN_140026798(uVar4);
      }
    }
    else {
      lVar3 = FUN_140001794(uVar4);
    }
    *param_1 = lVar3;
    param_1[1] = lVar3;
    param_1[2] = uVar4 + lVar3;
    return;
  }
                    /* WARNING: Subroutine does not return */
  FUN_140004bc4();
}

