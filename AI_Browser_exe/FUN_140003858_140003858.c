// FUN_140003858 @ 140003858

void FUN_140003858(undefined8 *param_1)

{
  LPVOID pvVar1;
  LPVOID pvVar2;
  
  *param_1 = JpError<std::runtime_error>::vftable;
  param_1[1] = JpError<std::runtime_error>::vftable;
  if (0xf < (ulonglong)param_1[7]) {
    pvVar1 = (LPVOID)param_1[4];
    pvVar2 = pvVar1;
    if ((0xfff < param_1[7] + 1) &&
       (pvVar2 = *(LPVOID *)((longlong)pvVar1 + -8),
       0x1f < (ulonglong)((longlong)pvVar1 + (-8 - (longlong)pvVar2)))) {
                    /* WARNING: Subroutine does not return */
      FUN_14002d050();
    }
    thunk_FUN_14002d0c8(pvVar2);
  }
  param_1[6] = 0;
  param_1[7] = 0xf;
  *(undefined1 *)(param_1 + 4) = 0;
  param_1[1] = std::exception::vftable;
  __std_exception_destroy(param_1 + 2);
  return;
}

