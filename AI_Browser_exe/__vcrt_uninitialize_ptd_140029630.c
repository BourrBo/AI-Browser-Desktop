// __vcrt_uninitialize_ptd @ 140029630

/* Library Function - Single Match
    __vcrt_uninitialize_ptd
   
   Library: Visual Studio 2019 Release */

undefined1 __vcrt_uninitialize_ptd(void)

{
  if (DAT_140071390 != -1) {
    __vcrt_FlsFree(DAT_140071390);
    DAT_140071390 = -1;
  }
  return 1;
}

