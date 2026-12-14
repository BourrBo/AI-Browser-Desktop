// FUN_1400542a0 @ 1400542a0

void FUN_1400542a0(undefined8 param_1,longlong param_2)

{
  if ((*(uint *)(param_2 + 0x40) & 1) != 0) {
    *(uint *)(param_2 + 0x40) = *(uint *)(param_2 + 0x40) & 0xfffffffe;
    FID_conflict__Tidy_deallocate(*(longlong **)(param_2 + 0x48));
  }
  return;
}

