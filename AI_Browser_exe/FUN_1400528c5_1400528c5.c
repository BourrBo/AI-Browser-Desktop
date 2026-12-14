// FUN_1400528c5 @ 1400528c5

void FUN_1400528c5(undefined8 param_1,longlong param_2)

{
  if ((*(uint *)(param_2 + 0x20) & 2) != 0) {
    *(uint *)(param_2 + 0x20) = *(uint *)(param_2 + 0x20) & 0xfffffffd;
    FID_conflict__Tidy_deallocate((longlong *)(param_2 + 0x60));
  }
  return;
}

