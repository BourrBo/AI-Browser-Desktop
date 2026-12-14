// FUN_140005cc0 @ 140005cc0

void FUN_140005cc0(undefined8 param_1,LPVOID param_2,longlong param_3)

{
  LPVOID pvVar1;
  
  pvVar1 = param_2;
  if ((0xfff < (ulonglong)(param_3 << 5)) &&
     (pvVar1 = *(LPVOID *)((longlong)param_2 + -8),
     0x1f < (ulonglong)((longlong)param_2 + (-8 - (longlong)pvVar1)))) {
                    /* WARNING: Subroutine does not return */
    FUN_14002d050();
  }
  thunk_FUN_14002d0c8(pvVar1);
  return;
}

