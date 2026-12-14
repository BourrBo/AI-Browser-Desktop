// FUN_140052afc @ 140052afc

void FUN_140052afc(undefined8 param_1,longlong param_2)

{
  if ((*(uint *)(param_2 + 0x20) & 1) != 0) {
    *(uint *)(param_2 + 0x20) = *(uint *)(param_2 + 0x20) & 0xfffffffe;
    FID_conflict__Tidy_deallocate(*(longlong **)(param_2 + 0x58));
  }
  return;
}

