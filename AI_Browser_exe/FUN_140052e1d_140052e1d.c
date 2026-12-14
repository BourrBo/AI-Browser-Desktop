// FUN_140052e1d @ 140052e1d

void FUN_140052e1d(undefined8 param_1,longlong param_2)

{
  if ((*(uint *)(param_2 + 0x30) & 4) != 0) {
    *(uint *)(param_2 + 0x30) = *(uint *)(param_2 + 0x30) & 0xfffffffb;
    FID_conflict__Tidy_deallocate((longlong *)(param_2 + 0x60));
  }
  return;
}

