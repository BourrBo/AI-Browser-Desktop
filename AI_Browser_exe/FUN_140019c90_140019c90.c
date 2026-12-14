// FUN_140019c90 @ 140019c90

void FUN_140019c90(longlong *param_1)

{
  LPVOID pvVar1;
  LPVOID pvVar2;
  
  FUN_140004ccc(param_1 + 10);
  FUN_140004ccc(param_1 + 7);
  FUN_14001a498(param_1 + 4);
  if (0xf < (ulonglong)param_1[3]) {
    pvVar1 = (LPVOID)*param_1;
    pvVar2 = pvVar1;
    if ((0xfff < param_1[3] + 1U) &&
       (pvVar2 = *(LPVOID *)((longlong)pvVar1 + -8),
       0x1f < (ulonglong)((longlong)pvVar1 + (-8 - (longlong)pvVar2)))) {
                    /* WARNING: Subroutine does not return */
      FUN_14002d050();
    }
    thunk_FUN_14002d0c8(pvVar2);
  }
  param_1[2] = 0;
  param_1[3] = 0xf;
  *(undefined1 *)param_1 = 0;
  return;
}

