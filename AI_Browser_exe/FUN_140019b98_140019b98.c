// FUN_140019b98 @ 140019b98

void FUN_140019b98(longlong *param_1)

{
  LPVOID pvVar1;
  LPVOID pvVar2;
  
  if (0xf < (ulonglong)param_1[9]) {
    pvVar1 = (LPVOID)param_1[6];
    pvVar2 = pvVar1;
    if ((0xfff < param_1[9] + 1U) &&
       (pvVar2 = *(LPVOID *)((longlong)pvVar1 + -8),
       0x1f < (ulonglong)((longlong)pvVar1 + (-8 - (longlong)pvVar2)))) {
                    /* WARNING: Subroutine does not return */
      FUN_14002d050();
    }
    thunk_FUN_14002d0c8(pvVar2);
  }
  param_1[8] = 0;
  param_1[9] = 0xf;
  *(undefined1 *)(param_1 + 6) = 0;
  if ((HMODULE)param_1[4] != (HMODULE)0x0) {
    FUN_14001e578((HMODULE)param_1[4]);
  }
  FID_conflict__Tidy_deallocate(param_1);
  return;
}

