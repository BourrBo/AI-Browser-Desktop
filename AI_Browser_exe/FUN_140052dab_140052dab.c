// FUN_140052dab @ 140052dab

void FUN_140052dab(undefined8 param_1,longlong param_2)

{
  if ((*(uint *)(param_2 + 0x20) & 4) != 0) {
    *(uint *)(param_2 + 0x20) = *(uint *)(param_2 + 0x20) & 0xfffffffb;
    FID_conflict__Tidy_deallocate((longlong *)(param_2 + 0x50));
  }
  return;
}

