// FUN_14005314d @ 14005314d

void FUN_14005314d(undefined8 param_1,longlong param_2)

{
  if ((*(uint *)(param_2 + 0x20) & 2) != 0) {
    *(uint *)(param_2 + 0x20) = *(uint *)(param_2 + 0x20) & 0xfffffffd;
    FID_conflict__Tidy_deallocate((longlong *)(param_2 + 0x150));
  }
  return;
}

