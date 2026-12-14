// FUN_1400178c0 @ 1400178c0

void FUN_1400178c0(longlong *param_1,longlong param_2,longlong param_3,longlong param_4)

{
  LPVOID pvVar1;
  LPVOID pvVar2;
  
  pvVar1 = (LPVOID)*param_1;
  if (pvVar1 != (LPVOID)0x0) {
    pvVar2 = pvVar1;
    if ((0xfff < (ulonglong)((param_1[2] - (longlong)pvVar1 >> 1) * 2)) &&
       (pvVar2 = *(LPVOID *)((longlong)pvVar1 + -8),
       0x1f < (ulonglong)((longlong)pvVar1 + (-8 - (longlong)pvVar2)))) {
                    /* WARNING: Subroutine does not return */
      FUN_14002d050();
    }
    thunk_FUN_14002d0c8(pvVar2);
  }
  *param_1 = param_2;
  param_1[1] = param_2 + param_3 * 2;
  param_1[2] = param_2 + param_4 * 2;
  return;
}

