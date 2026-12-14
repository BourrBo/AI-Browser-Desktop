// FUN_140004500 @ 140004500

void FUN_140004500(longlong *param_1,longlong param_2,longlong param_3,longlong param_4)

{
  longlong *plVar1;
  LPVOID pvVar2;
  LPVOID pvVar3;
  longlong *plVar4;
  
  plVar4 = (longlong *)*param_1;
  if (plVar4 != (longlong *)0x0) {
    plVar1 = (longlong *)param_1[1];
    for (; plVar4 != plVar1; plVar4 = plVar4 + 4) {
      FID_conflict__Tidy_deallocate(plVar4);
    }
    pvVar2 = (LPVOID)*param_1;
    pvVar3 = pvVar2;
    if ((0xfff < (param_1[2] - (longlong)pvVar2 & 0xffffffffffffffe0U)) &&
       (pvVar3 = *(LPVOID *)((longlong)pvVar2 + -8),
       0x1f < (ulonglong)((longlong)pvVar2 + (-8 - (longlong)pvVar3)))) {
                    /* WARNING: Subroutine does not return */
      FUN_14002d050();
    }
    thunk_FUN_14002d0c8(pvVar3);
  }
  *param_1 = param_2;
  param_1[1] = param_3 * 0x20 + param_2;
  param_1[2] = param_4 * 0x20 + param_2;
  return;
}

