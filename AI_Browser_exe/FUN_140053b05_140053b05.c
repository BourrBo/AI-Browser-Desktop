// FUN_140053b05 @ 140053b05

void FUN_140053b05(undefined8 param_1,longlong param_2)

{
  if ((*(uint *)(param_2 + 0x30) & 2) != 0) {
    *(uint *)(param_2 + 0x30) = *(uint *)(param_2 + 0x30) & 0xfffffffd;
    FID_conflict__Tidy_deallocate((longlong *)(param_2 + 200));
  }
  return;
}

