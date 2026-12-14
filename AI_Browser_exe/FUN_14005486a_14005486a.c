// FUN_14005486a @ 14005486a

void FUN_14005486a(undefined8 param_1,longlong param_2)

{
  if (*(longlong *)(param_2 + 0x20) == 0) {
    __acrt_stdio_free_stream(*(undefined8 *)(param_2 + 0x40));
  }
  FUN_1400339f0(*(longlong *)(param_2 + 0x40));
  return;
}

