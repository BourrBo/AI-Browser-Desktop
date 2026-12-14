// FUN_1400546e2 @ 1400546e2

void FUN_1400546e2(void)

{
  longlong lVar1;
  
  lVar1 = FUN_1400294bc();
  if (0 < *(int *)(lVar1 + 0x30)) {
    lVar1 = FUN_1400294bc();
    *(int *)(lVar1 + 0x30) = *(int *)(lVar1 + 0x30) + -1;
  }
  return;
}

