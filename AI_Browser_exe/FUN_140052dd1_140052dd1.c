// FUN_140052dd1 @ 140052dd1

void FUN_140052dd1(undefined8 param_1,longlong param_2)

{
  if ((*(uint *)(param_2 + 0x30) & 1) != 0) {
    *(uint *)(param_2 + 0x30) = *(uint *)(param_2 + 0x30) & 0xfffffffe;
    FID_conflict__Tidy_deallocate((longlong *)(param_2 + 0x60));
  }
  return;
}

