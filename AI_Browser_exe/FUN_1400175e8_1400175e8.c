// FUN_1400175e8 @ 1400175e8

void FUN_1400175e8(undefined8 *param_1)

{
  longlong *plVar1;
  LPVOID pvVar2;
  LPVOID pvVar3;
  
  plVar1 = (longlong *)*param_1;
  if ((plVar1 != (longlong *)0x0) && (pvVar2 = (LPVOID)*plVar1, pvVar2 != (LPVOID)0x0)) {
    pvVar3 = pvVar2;
    if ((0xfff < (ulonglong)((plVar1[2] - (longlong)pvVar2 >> 1) * 2)) &&
       (pvVar3 = *(LPVOID *)((longlong)pvVar2 + -8),
       0x1f < (ulonglong)((longlong)pvVar2 + (-8 - (longlong)pvVar3)))) {
                    /* WARNING: Subroutine does not return */
      FUN_14002d050();
    }
    thunk_FUN_14002d0c8(pvVar3);
    *plVar1 = 0;
    plVar1[1] = 0;
    plVar1[2] = 0;
  }
  return;
}

