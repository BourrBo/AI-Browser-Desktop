// FUN_140052df7 @ 140052df7

void FUN_140052df7(undefined8 param_1,longlong param_2)

{
  if ((*(uint *)(param_2 + 0x30) & 2) != 0) {
    *(uint *)(param_2 + 0x30) = *(uint *)(param_2 + 0x30) & 0xfffffffd;
    FID_conflict__Tidy_deallocate((longlong *)(param_2 + 0x40));
  }
  return;
}

