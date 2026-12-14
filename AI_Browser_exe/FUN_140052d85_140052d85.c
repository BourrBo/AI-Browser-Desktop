// FUN_140052d85 @ 140052d85

void FUN_140052d85(undefined8 param_1,longlong param_2)

{
  if ((*(uint *)(param_2 + 0x20) & 2) != 0) {
    *(uint *)(param_2 + 0x20) = *(uint *)(param_2 + 0x20) & 0xfffffffd;
    FID_conflict__Tidy_deallocate((longlong *)(param_2 + 0x70));
  }
  return;
}

