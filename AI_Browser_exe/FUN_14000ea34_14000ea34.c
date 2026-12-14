// FUN_14000ea34 @ 14000ea34

void FUN_14000ea34(void)

{
  code *pcVar1;
  
  FUN_140024e64(0x140056148);
  pcVar1 = (code *)swi(3);
  (*pcVar1)();
  return;
}

