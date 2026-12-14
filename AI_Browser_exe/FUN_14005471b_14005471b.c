// FUN_14005471b @ 14005471b

void FUN_14005471b(void)

{
  longlong lVar1;
  
  lVar1 = FUN_1400294bc();
  if (0 < *(int *)(lVar1 + 0x30)) {
    lVar1 = FUN_1400294bc();
    *(int *)(lVar1 + 0x30) = *(int *)(lVar1 + 0x30) + -1;
  }
  return;
}

