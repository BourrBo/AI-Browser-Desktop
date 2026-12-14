// FUN_140053542 @ 140053542

void FUN_140053542(undefined8 param_1,longlong param_2)

{
  if ((*(uint *)(param_2 + 0x20) & 0x20) != 0) {
    *(uint *)(param_2 + 0x20) = *(uint *)(param_2 + 0x20) & 0xffffffdf;
    FID_conflict__Tidy_deallocate((longlong *)(param_2 + 0x50));
  }
  return;
}

