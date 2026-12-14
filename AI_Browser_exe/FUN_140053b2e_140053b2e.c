// FUN_140053b2e @ 140053b2e

void FUN_140053b2e(undefined8 param_1,longlong param_2)

{
  if ((*(uint *)(param_2 + 0x30) & 4) != 0) {
    *(uint *)(param_2 + 0x30) = *(uint *)(param_2 + 0x30) & 0xfffffffb;
    FID_conflict__Tidy_deallocate((longlong *)(param_2 + 0x1d0));
  }
  return;
}

