// FUN_140001794 @ 140001794

void FUN_140001794(ulonglong param_1)

{
  longlong lVar1;
  
  if (param_1 + 0x27 <= param_1) {
                    /* WARNING: Subroutine does not return */
    FUN_140004bc4();
  }
  lVar1 = FUN_140026798(param_1 + 0x27);
  if (lVar1 != 0) {
    *(longlong *)((lVar1 + 0x27U & 0xffffffffffffffe0) - 8) = lVar1;
    return;
  }
                    /* WARNING: Subroutine does not return */
  FUN_14002d050();
}

